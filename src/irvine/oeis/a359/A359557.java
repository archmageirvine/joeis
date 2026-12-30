package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A359557 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number which has not appeared such that all the distinct prime factors of a(n-2) + a(n-1) are factors of a(n).
 * @author Gregory Morse
 */
public class A359557 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A359557() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(Functions.RAD.z(i.add(j)));
  }
}
