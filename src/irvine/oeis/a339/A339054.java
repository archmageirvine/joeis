package irvine.oeis.a339;

/**
 * A339054 a(n) = least k such that the first n-block in A339052 occurs in A339051 beginning at the k-th term.
 * @author Gregory Morse
 */
public class A339054 extends A339053 {

  /** Construct the sequence. */
  public A339054() {
    super(new A339052(), new A339051());
  }
}
