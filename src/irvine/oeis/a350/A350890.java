package irvine.oeis.a350;

/**
 * A350890 Triangle T(n,k), n &gt;= 1, 1 &lt;= k &lt;= n, read by rows, where T(n,k) is the number of partitions of n such that (smallest part) = k*(number of parts).
 * @author Gregory Morse
 */
public class A350890 extends A350889 {

  @Override
  protected int length(final int j, final int k) {
    return j;
  }
}
