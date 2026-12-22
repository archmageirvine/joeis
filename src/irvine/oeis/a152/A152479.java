package irvine.oeis.a152;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a072.A072214;

/**
 * A152479 Products of partition numbers of Fibonacci numbers.
 * @author Gregory Morse
 */
public class A152479 extends LambdaSequence {

  /** Construct the sequence. */
  public A152479() {
    this(DirectSequence.forceCreate(0, new A072214()));
  }

  private A152479(final DirectSequence a072214) {
    super(1, n ->
      Integers.SINGLETON.product(1, Z.valueOf(n).subtract(1).longValueExact(),
        i -> a072214.a(Z.valueOf(i))));
  }
}
