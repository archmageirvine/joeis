package irvine.oeis.a154;

/**
 * A154493 a(n+1)-+a(n)=prime, a(n+1)*a(n)=Average of twin prime pairs, a(1)=1,a(2)=4.
 * @author Gregory Morse
 */
public class A154493 extends A154484 {

  /** Construct the sequence. */
  public A154493() {
    super(1, 4, true);
  }
}
