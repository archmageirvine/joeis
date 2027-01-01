package irvine.oeis.a361;

/**
 * A361231 a(1)=2; a(n) is the largest k for which the sum a(n-1) + a(n-2) + ... + a(n-k) is prime; if no such k exists, a(n)=-1.
 * @author Gregory Morse
 */
public class A361231 extends A361178 {

  /** Construct the sequence. */
  public A361231() {
    super(2);
  }
}
