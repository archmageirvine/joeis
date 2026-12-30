package irvine.oeis.a127;

/**
 * A127538 Triangle read by rows: T(n,k) is the number of ordered trees with n edges having k odd-length branches starting at the root (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A127538 extends A127158 {

  /** Construct the sequence. */
  public A127538() {
    super(j -> (j & 1) == 1, false);
  }
}
