package irvine.oeis.a169;

/**
 * A169924 Values of n &gt;= 0 such that 4*n-40+360/(n+9) is an integer.
 * @author Georg Fischer
 */
public class A169924 extends A169922 {

  /** Construct the sequence. */
  public A169924() {
    super(360, 9, d -> d - 9);
  }
}
