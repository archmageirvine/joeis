package irvine.oeis.a060;

/**
 * A060729 a(n+1) = a(n) + a(n minus the number of terms of the same parity as n so far).
 * @author Sean A. Irvine
 */
public class A060729 extends A060730 {

  /** Construct the sequence. */
  public A060729() {
    super(2);
  }

  @Override
  protected int residue(final int n) {
    return (n - 1) & 1;
  }
}
