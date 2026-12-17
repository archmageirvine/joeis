package irvine.oeis.a032;

import irvine.oeis.transform.DistinctBlockSizes;

/**
 * A032303 "EFK" (unordered, size, unlabeled) transform of 2,1,1,1,...
 * @author Sean A. Irvine
 */
public class A032303 extends DistinctBlockSizes {

  /** Construct the sequence. */
  public A032303() {
    super(false, k -> k == 1 ? 2 : 1);
  }
}
