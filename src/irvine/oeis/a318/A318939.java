package irvine.oeis.a318;

/**
 * A318939 If n=0 then 1 otherwise 48*(1+12*A318935(n))*(sum of cubes of odd divisors of n).
 * @author Gregory Morse
 */
public class A318939 extends A318938 {

  /** Construct the sequence. */
  public A318939() {
    super(48, 12);
  }
}
