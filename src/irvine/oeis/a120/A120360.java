package irvine.oeis.a120;

/**
 * A120360 Even refactorable numbers k such that the number of odd divisors of k and the number of even divisors of k are both even divisors of k.
 * @author Gregory Morse
 */
public class A120360 extends A120350 {

  @Override
  protected boolean accept(final long oddCount) {
    return (oddCount & 1) == 0;
  }
}
