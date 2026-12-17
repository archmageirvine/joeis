package irvine.oeis.a032;

import irvine.oeis.transform.DistinctBlockSizes;

/**
 * A032297 "EFJ" (unordered, size, labeled) transform of 2,2,2,2,...
 * @author Sean A. Irvine
 */
public class A032297 extends DistinctBlockSizes {

  /** Construct the sequence. */
  public A032297() {
    super(true, k -> 2);
  }
}
