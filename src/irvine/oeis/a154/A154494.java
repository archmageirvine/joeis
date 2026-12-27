package irvine.oeis.a154;

/**
 * A154494 a(n+1) -+ a(n) = prime, a(n+1)*a(n) = average of twin prime pairs, a(1)=1, a(2)=6.
 * @author Gregory Morse
 */
public class A154494 extends A154484 {

  /** Construct the sequence. */
  public A154494() {
    super(1, 6, true);
  }
}
