package irvine.oeis.a305;

/**
 * A305814 a(n) = Product_{d|n, d&gt;1} prime(A305788(d)-1).
 * @author Gregory Morse
 */
public class A305814 extends A305792 {

  /** Construct the sequence. */
  public A305814() {
    super(new A305788(), false);
  }
}
