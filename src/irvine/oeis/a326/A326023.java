package irvine.oeis.a326;

/**
 * A326023 Number of subsets of {1..n} containing all of their integer quotients.
 * @author Gregory Morse
 */
public class A326023 extends A326078 {

  /** Construct the sequence. */
  public A326023() {
    super(0, Rule.QUOTIENT, One.REQUIRED);
  }
}
