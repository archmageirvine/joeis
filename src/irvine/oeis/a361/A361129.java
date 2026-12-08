package irvine.oeis.a361;

/**
 * A361129 Let b = A360519; let Lg = gcd(b(n-1),b(n)), Rg = gcd(b(n),b(n+1)); let L(n) = prod_{primes p|Lg} p-part of b(n), R(n) = prod_{primes p|Rg} p-part of b(n), M(n) = b(n)/(L(n)*R(n)); sequence gives M(n).
 * of b(n), R(n) = prod_{primes p|Rg} p-part of b(n), M(n) = b(n)/(L(n)*R(n)); sequence gives M(n).
 * @author Gregory Morse
 */
public class A361129 extends A361128 {

  /** Construct the sequence. */
  public A361129() {
    super(0);
  }
}
