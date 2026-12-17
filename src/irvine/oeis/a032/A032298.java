package irvine.oeis.a032;

import irvine.oeis.transform.DistinctBlockSizes;

/**
 * A032298 "EFJ" (unordered, size, labeled) transform of 2,1,1,1,...
 * @author Sean A. Irvine
 */
public class A032298 extends DistinctBlockSizes {

  /** Construct the sequence. */
  public A032298() {
    super(true, k -> k == 1 ? 2 : 1);
  }
}
