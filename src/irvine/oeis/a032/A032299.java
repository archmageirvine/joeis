package irvine.oeis.a032;

import irvine.oeis.transform.DistinctBlockSizes;

/**
 * A032299 "EFJ" (unordered, size, labeled) transform of 1,2,3,4,...
 * @author Sean A. Irvine
 */
public class A032299 extends DistinctBlockSizes {

  /** Construct the sequence. */
  public A032299() {
    super(true, k -> k);
  }
}
