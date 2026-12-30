package irvine.oeis.a143;

/**
 * A143222 a(0)=0. For n &gt;=1, a(n) = 0 if the binary representation of n occurs at least once in the concatenation of (a(0),a(1),...,a(n-1)). a(n) = 1 otherwise.
 * @author Gregory Morse
 */
public class A143222 extends A143220 {

  /** Construct the sequence. */
  public A143222() {
    super(0, false);
  }
}
