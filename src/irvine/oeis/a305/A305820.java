package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a010.A010056;
import irvine.oeis.a072.A072649;

/**
 * A305820 Filter sequence for a(Fibonacci numbers &gt; 1) = constant sequences.
 * @author Gregory Morse
 */
public class A305820 extends LambdaSequence {

  /** Construct the sequence. */
  public A305820() {
    this(DirectSequence.forceCreate(0, new A010056()), DirectSequence.forceCreate(1, new A072649()));
  }

  private A305820(final DirectSequence a010056, final DirectSequence a072649) {
    super(0, n ->
      (Z.valueOf(n)
        .compareTo(Z.ONE) <= 0) ? Z.valueOf(n) : (Z.ONE.equals(a010056.a(Z.valueOf(n))) ? Z.TWO : Z.TWO
        .add(n).subtract(a072649.a(Z.valueOf(n)))));
  }
}
