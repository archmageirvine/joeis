package irvine.oeis.a169;

/**
 * A169926 Values of n &gt;= 0 such that 3*n-45+360/(n/2+8) is an integer.
 * @author Georg Fischer
 */
public class A169926 extends A169922 {

  /** Construct the sequence. */
  public A169926() {
    super(720, 16, d -> d - 16);
  }
}
