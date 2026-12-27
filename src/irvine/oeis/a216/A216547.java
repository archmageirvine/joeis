package irvine.oeis.a216;

/**
 * A216547 Decimal expansion of 2*Sum_{k=1..5000000} (-1)^(k-1)/(2k-1).
 * @author Gregory Morse
 */
public class A216547 extends A216543 {

  /** Construct the sequence. */
  public A216547() {
    super(1, 5000000, 2);
  }
}
