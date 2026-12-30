package irvine.oeis.a326;

/**
 * A326079 Number of subsets of {1..n} containing all of their integer quotients &gt; 1.
 * @author Gregory Morse
 */
public class A326079 extends A326078 {

  /** Construct the sequence. */
  public A326079() {
    super(0, Rule.QUOTIENT, One.OPTIONAL);
  }
}
