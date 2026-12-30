package irvine.oeis.a283;

/**
 * A283472 a(n) = A004001(A004001(n-1)) AND A004001(n-A004001(n-1)), a(1) = a(2) = 0.
 * @author Gregory Morse
 */
public class A283472 extends A283469 {

  /** Construct the sequence. */
  public A283472() {
    super(0, (x, y) -> x & y);
  }
}
