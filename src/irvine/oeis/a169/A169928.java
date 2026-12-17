package irvine.oeis.a169;

/**
 * A169928 Values of n &gt;= 7 such that 10*n-122+360/n is an integer.
 * @author Georg Fischer
 */
public class A169928 extends A169922 {

  /** Construct the sequence. */
  public A169928() {
    super(360, 7, d -> d);
  }
}
