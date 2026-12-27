package irvine.oeis.a305;

/**
 * A305984 a(n) = Product_{d|n, d&gt;1} prime(A305793(1+d)-1), where A305973(k) records the prime signature of 2k-1.
 * @author Gregory Morse
 */
public class A305984 extends A305792 {

  /** Construct the sequence. */
  public A305984() {
    super(new A305973().skip(), false);
  }
}
