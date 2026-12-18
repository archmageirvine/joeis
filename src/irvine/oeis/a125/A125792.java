package irvine.oeis.a125;

import irvine.math.z.Z;

/**
 * A125792 Column 2 of table A125790; also equals row sums of matrix power A078121^2.
 * @author Georg Fischer
 */
public class A125792 extends A125790 {

  private long mN = -1;

  @Override
  public Z next() {
    return get(++mN, 2L);
  }
}
