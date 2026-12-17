package irvine.oeis.a169;

/**
 * A169927 Integer values of 3*n-45+360/(n/2+8) (see A169926).
 * @author Georg Fischer
 */
public class A169927 extends A169922 {

  /** Construct the sequence. */
  public A169927() {
    super(720, 16, d -> 3 * (d - 16) - 45 + 720 / d);
  }
}
