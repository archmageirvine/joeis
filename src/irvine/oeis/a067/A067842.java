package irvine.oeis.a067;

import irvine.oeis.a007.A007097;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A067842 Expansion of 1/Product_{k=1..infinity} (1-x^A007097(k)).
 * @author Sean A. Irvine
 */
public class A067842 extends PartSizePartitions {

  /** Construct the sequence. */
  public A067842() {
    super(0, new A007097().skip());
  }
}
