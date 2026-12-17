package irvine.oeis.a033;

/**
 * A033500 a(n) = a(n-1) + a(round(2*(n-1)/3)) + a(round((n-1)/3)) with a(1)=1, a(2)=2.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A033500 extends A033498 {

  /** Construct the sequence. */
  public A033500() {
    super(2);
  }
}
