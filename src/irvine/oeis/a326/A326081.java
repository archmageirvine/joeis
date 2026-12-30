package irvine.oeis.a326;

/**
 * A326081 Number of subsets of {1..n} containing the product of any set of distinct elements whose product is &lt;= n.
 * @author Gregory Morse
 */
public class A326081 extends A326078 {

  /** Construct the sequence. */
  public A326081() {
    super(0, Rule.DISTINCT, One.OPTIONAL);
  }
}
