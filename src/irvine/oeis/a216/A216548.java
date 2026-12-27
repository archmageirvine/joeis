package irvine.oeis.a216;

/**
 * A216548 Decimal expansion of 4*Sum_{k=1..5000000} (-1)^(k-1)/(2k-1).
 * @author Gregory Morse
 */
public class A216548 extends A216543 {

  /** Construct the sequence. */
  public A216548() {
    super(1, 5000000, 4);
  }
}
