package irvine.oeis.a033;

/**
 * A033499 a(n) = a(n-1) + a(round(2*(n-1)/3)) + a(round((n-1)/3)) with a(1)=a(2)=1.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A033499 extends A033498 {

  /** Construct the sequence. */
  public A033499() {
    super(1);
  }
}
