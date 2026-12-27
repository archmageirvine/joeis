package irvine.oeis.a154;

/**
 * A154495 a(n+1)-+a(n)=prime, a(n+1)*a(n)=Average of twin prime pairs, a(1)=2,a(2)=9.
 * @author Gregory Morse
 */
public class A154495 extends A154484 {

  /** Construct the sequence. */
  public A154495() {
    super(2, 9, true);
  }
}
