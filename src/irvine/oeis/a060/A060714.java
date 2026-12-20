package irvine.oeis.a060;

/**
 * A060714 a(n) = a(n-1) + a(n-1 minus the number of terms of the same parity as n so far).
 * @author Sean A. Irvine
 */
public class A060714 extends A060730 {

  /** Construct the sequence. */
  public A060714() {
    super(2);
  }
}
