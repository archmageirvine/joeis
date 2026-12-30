package irvine.oeis.a326;

/**
 * A326076 Number of subsets of {1..n} containing all of their integer products &lt;= n.
 * @author Gregory Morse
 */
public class A326076 extends A326078 {

  /** Construct the sequence. */
  public A326076() {
    super(0, Rule.PRODUCT, One.OPTIONAL);
  }
}
