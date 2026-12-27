package irvine.oeis.a370;

/**
 * A370507 T(n,k) is the number permutations p of [n] that are k-dist-increasing but not j-dist-increasing for any j&lt;k, where p is j-dist-increasing if j&gt;=0 and p(i)&lt;p(i+j) for all i in [n-j]; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A370507 extends A370506 {

  /** Construct the sequence. */
  public A370507() {
    super(true);
  }
}
