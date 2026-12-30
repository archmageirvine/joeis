package irvine.oeis.a127;

/**
 * A127541 Triangle read by rows: T(n,k) is the number of ordered trees with n edges having k even-length branches starting at the root (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A127541 extends A127158 {

  /** Construct the sequence. */
  public A127541() {
    super(j -> (j & 1) == 0, true);
  }
}
