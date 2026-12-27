package irvine.oeis.a216;

/**
 * A216545 Decimal expansion of 2*Sum_{k=1..500000} (-1)^(k-1)/(2k-1).
 * @author Gregory Morse
 */
public class A216545 extends A216543 {

  /** Construct the sequence. */
  public A216545() {
    super(1, 500000, 2);
  }
}
