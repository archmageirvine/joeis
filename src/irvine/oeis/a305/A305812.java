package irvine.oeis.a305;

/**
 * A305812 a(1) = 0; for n &gt; 1, a(n) = Product_{d|n, 1 &lt; d &lt; n} prime(A305788(d)-1).
 * @author Gregory Morse
 */
public class A305812 extends A305792 {

  /** Construct the sequence. */
  public A305812() {
    super(new A305788(), true);
  }
}
