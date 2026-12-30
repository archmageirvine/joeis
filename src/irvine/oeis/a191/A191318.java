package irvine.oeis.a191;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A191318 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths of length n (i.e., Motzkin paths of length n with no (1,0) steps at positive heights) having pyramid weight equal to k.
 * @author Gregory Morse
 */
public class A191318 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A191318() {
    super(Mode.DISPERSED, Statistic.PYRAMID_WEIGHT, n -> n / 2);
  }
}
