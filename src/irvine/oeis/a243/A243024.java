package irvine.oeis.a243;

/**
 * A243024 Consider a k-digit number m = d_(k)*10^(k-1) + d_(k-1)*10^(k-2) + ... + d_(2)*10 + d_(1). Sequence lists the numbers m that divide Sum_{i=1..k-1}{d_(i)^d_(i+1)}+d_(k)^d_(1).
 * @author Georg Fischer, Gregory Morse
 */
public class A243024 extends A243023 {

  /** Construct the sequence. */
  public A243024() {
    super(true);
  }
}
