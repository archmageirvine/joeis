package irvine.oeis.a037;

/**
 * A037229 Numbers k such that pi(k) &gt;= phi(k).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A037229 extends A037171 {

  /** Construct the sequence. */
  public A037229() {
    super(0, d -> d <= 0);
  }
}
