package irvine.oeis.a169;

/**
 * A169929 Integer values of 10*n-122+360/n for n &gt;= 7 (see A169928).
 * @author Georg Fischer
 */
public class A169929 extends A169922 {

  /** Construct the sequence. */
  public A169929() {
    super(360, 7, d -> 10 * d - 122 + 360 / d);
  }
}
