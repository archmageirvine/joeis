package irvine.oeis.a005;

/**
 * A005707 a(1) = a(2) = a(3) = a(4) = 1, a(n) = a(a(n-1))+a(n-a(n-1)) for n &gt;= 5.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A005707 extends A005350 {

  /** Construct the sequence. */
  public A005707() {
    super(1, 4, 1);
  }
}
