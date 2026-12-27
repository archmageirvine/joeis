package irvine.oeis.a320;

/**
 * A320474 a(n) = floor(x(n)), where (x(n),y(n)) are defined by the Chirikov "standard map" y(n) = y(n-1) + sin(x(n-1)), x(n) = x(n-1) + y(n), with x(0)=y(0)=1.
 * @author Gregory Morse
 */
public class A320474 extends A320472 {

  /** Construct the sequence. */
  public A320474() {
    super(false);
  }
}
