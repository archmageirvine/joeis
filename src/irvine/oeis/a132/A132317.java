package irvine.oeis.a132;

/**
 * A132317 a(n) = [x^(2^n)] Product_{i=0..n} (1 + x^(2^i) )^(2^(n-i)); equals column 1 of triangle A132318.
 * @author Gregory Morse
 */
public class A132317 extends A132316 {

  /** Construct the sequence. */
  public A132317() {
    super(true);
  }
}
