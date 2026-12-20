package irvine.oeis.a046;

import irvine.math.z.ZUtils;
import irvine.oeis.a005.A005282;

/**
 * A046185 A B2-sequence due to Rachel Lewis.
 * @author Sean A. Irvine
 */
public class A046185 extends A005282 {

  // Lewis prescribes the first 68 terms, then extends greedily.
  private static final long[] SEED = {1, 2, 4, 8, 13, 21, 31, 45, 66, 81, 97, 123, 148, 182, 204, 252, 291, 324, 352, 415, 486, 540, 651, 706, 781, 864, 963, 1003, 1148, 1217, 1371, 1409, 1523, 1673, 1974, 2105, 2191, 2317, 2496, 2652, 2726, 2858, 3219, 3268, 3500, 3605, 3864, 3962, 4237, 4334, 4659, 4767, 5235, 5282, 5545, 5798, 6285, 6452, 6752, 7305, 7433, 7523, 8024, 8679, 9012, 9327, 9703, 10103};

  /** Construct the sequence. */
  public A046185() {
    super(0, ZUtils.toZ(SEED));
  }
}
