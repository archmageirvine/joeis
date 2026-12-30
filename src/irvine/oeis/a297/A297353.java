package irvine.oeis.a297;

/**
 * A297353 a(n) is the smallest positive number not yet in the sequence that if n is odd, contains the smallest digit in a(n-1), and if n is even, contains the largest digit in a(n-1); a(1)=0.
 * @author Gregory Morse
 */
public class A297353 extends A297352 {

  /** Construct the sequence. */
  public A297353() {
    super(false);
  }
}
