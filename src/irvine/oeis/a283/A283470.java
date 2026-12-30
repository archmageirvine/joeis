package irvine.oeis.a283;

/**
 * A283470 a(n) = A004001(A004001(n-1)) XOR A004001(n-A004001(n-1)), a(1) = a(2) = 1.
 * @author Gregory Morse
 */
public class A283470 extends A283469 {

  /** Construct the sequence. */
  public A283470() {
    super(1, (x, y) -> x ^ y);
  }
}
