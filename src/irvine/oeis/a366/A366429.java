package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000267;
import irvine.oeis.a002.A002024;
import irvine.oeis.a002.A002262;

/**
 * A366429 a(n) = maximum degree of vertices in the distance graph of the partitions of n.
 * @author Gregory Morse
 */
public class A366429 extends LambdaSequence {

  /** Construct the sequence. */
  public A366429() {
    this(DirectSequence.forceCreate(0, new A000267()), DirectSequence.forceCreate(1, new A002024()), DirectSequence.create(new A002262()));
  }

  private A366429(final DirectSequence a000267, final DirectSequence a002024, final DirectSequence a002262) {
    super(1, n ->
      Functions.BINOMIAL.z(a002024.a(Z.valueOf(n).add(1)).subtract(1), Z.TWO).multiply(2)
        .add(a000267.a(a002262.a(Z.valueOf(n)))).subtract(1));
  }
}
