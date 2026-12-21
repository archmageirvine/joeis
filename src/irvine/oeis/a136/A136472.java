package irvine.oeis.a136;

/**
 * A136472 Column 2 of triangle A136470 (scaled): a(n) = A136470(n+2,2)/4^n.
 * @author Gregory Morse
 */
public class A136472 extends A136468 {

  /** Construct the sequence. */
  public A136472() {
    super(new A136470(), 2);
  }
}
