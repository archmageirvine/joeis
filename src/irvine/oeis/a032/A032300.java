package irvine.oeis.a032;

import irvine.oeis.transform.DistinctBlockSizes;

/**
 * A032300 "EFJ" (unordered, size, labeled) transform of 1,3,5,7,...
 * @author Sean A. Irvine
 */
public class A032300 extends DistinctBlockSizes {

  /** Construct the sequence. */
  public A032300() {
    super(true, k -> 2L * k - 1);
  }
}
