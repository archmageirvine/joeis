package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a326.A326622;

/**
 * A327907 Numbers with more than one factorization into at factors &gt; 1 with integer mean.
 * @author Gregory Morse
 */
public class A327907 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A327907() {
    super(1, 1, new A326622(), t -> t.compareTo(Z.ONE) > 0);
  }
}
