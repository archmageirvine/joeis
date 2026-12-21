package irvine.oeis.a136;

/**
 * A136469 Column 2 of triangle A136467 (scaled): a(n) = A136467(n+2,2)/4^n.
 * @author Gregory Morse
 */
public class A136469 extends A136468 {

  /** Construct the sequence. */
  public A136469() {
    super(new A136467(), 2);
  }
}
