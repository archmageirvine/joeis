package irvine.oeis.a293;

/**
 * A293807 a(0) = a(1) = 1; a(n) = [x^n] Product_{k=1..n-1} 1/(1 - x^a(k))^a(k).
 * @author Gregory Morse
 */
public class A293807 extends A293806 {

  /** Construct the sequence. */
  public A293807() {
    super(true);
  }
}
