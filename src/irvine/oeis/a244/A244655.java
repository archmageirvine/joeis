package irvine.oeis.a244;

/**
 * A244655 Least number k such that 3^k ends in exactly n consecutive decreasing digits.
 * @author Georg Fischer
 */
public class A244655 extends A244613 {

  /** Construct the sequence. */
  public A244655() {
    // A decreasing run of ten digits would end in zero.
    super(3, -1, 9);
  }
}
