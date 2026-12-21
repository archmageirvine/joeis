package irvine.oeis.a136;

/**
 * A136471 Column 1 of triangle A136470 (scaled): a(n) = A136470(n+1,1)/2^n.
 * @author Gregory Morse
 */
public class A136471 extends A136468 {

  /** Construct the sequence. */
  public A136471() {
    super(new A136470(), 1);
  }
}
