package irvine.oeis.a169;

/**
 * A169923 Integer values of 3*n-36+360/(n+10) (see A169922).
 * @author Georg Fischer
 */
public class A169923 extends A169922 {

  /** Construct the sequence. */
  public A169923() {
    super(360, 10, d -> 3 * (d - 10) - 36 + 360 / d);
  }
}
