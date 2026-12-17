package irvine.oeis.a211;

/**
 * A211403 The smallest n-digit number where last k digits are divisible by k-th prime for k = 1..n.
 * @author Georg Fischer
 */
public class A211403 extends A211345 {

  /** Construct the sequence. */
  public A211403() {
    super(row -> row.get(0));
  }
}
