package irvine.oeis.a169;

/**
 * A169925 Integer values of 4*n-40+360/(n+9) (see A169924).
 * @author Georg Fischer
 */
public class A169925 extends A169922 {

  /** Construct the sequence. */
  public A169925() {
    super(360, 9, d -> 4 * (d - 9) - 40 + 360 / d);
  }
}
