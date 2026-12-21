package irvine.oeis.a309;

/**
 * A309937 Irregular triangle read by rows: T(n,k) is the number of compositions of n with 2k parts and circular differences all equal to 1 or -1, (n &gt;= 3, 1 &lt;= k &lt;= n/3).
 * @author Gregory Morse
 */
public class A309937 extends A309931 {

  /** Construct the sequence. */
  public A309937() {
    super(3, true, false);
  }
}
